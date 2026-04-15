package com.example.payment_service.services;

import com.example.payment_service.DTO.PaymentDTO;
import com.example.payment_service.entities.Payment;
import com.example.payment_service.entities.User;
import com.example.payment_service.interfaces.PaymentServiceInterface;
import com.example.payment_service.mappers.PaymentDTOMapper;
import com.example.payment_service.repositories.PaymentRepository;
import com.example.shared.types.PaymentStatus;
import com.example.shared.types.PaymentEventType;
import com.example.payment_service.types.requests.payments.PaymentRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService implements PaymentServiceInterface {

    private final RedisTemplate<String, PaymentDTO> cacheManager;
    private final PaymentRepository paymentRepository;
    private final String  REDIS_PAYMENT_CACHE_KEY = "payment";
    private final PaymentProducer paymentProducer;
    private final UserService userService;

    private final int CACHE_TTL = 3600; // 1 hour


    public PaymentDTO createPayment(PaymentRequest paymentRequest) {
        User user = userService.getDBUserById(paymentRequest.userId());
        Payment payment = new Payment(paymentRequest, PaymentStatus.NEW, user);
        paymentRepository.save(payment);
        paymentProducer.sendPayment(payment, PaymentEventType.PAYMENT_CREATED);
        log.info("Payment with id {} has been created", payment.getId());
        return PaymentDTOMapper.convertPaymentMapper(payment);
    }

    public PaymentDTO getPayment(Long id) {
        String cacheKey = REDIS_PAYMENT_CACHE_KEY + id;
        var payment = cacheManager.opsForValue().get(cacheKey);
        if (payment != null) {
            log.info("Payment with id {} has been found", id);
            return payment;
        }
        PaymentDTO dbPayment = PaymentDTOMapper.convertPaymentMapper(findPaymentByIdOrThrow(id)) ;
        cacheManager.opsForValue().set(cacheKey, dbPayment, CACHE_TTL, TimeUnit.SECONDS);
        return dbPayment;
    }

    @Transactional
    public PaymentDTO confirmPayment(Long id) {
        String cacheKey = REDIS_PAYMENT_CACHE_KEY + id;
        var payment = findPaymentByIdOrThrow(id);
        if (payment.getStatus() == PaymentStatus.SUCCEEDED) {
            throw new RuntimeException("Payment is not in NEW state");
        }

        payment.setStatus(PaymentStatus.SUCCEEDED);
        var savedPayment = paymentRepository.save(payment);
        cacheManager.delete(cacheKey);

        paymentProducer.sendPayment(payment, PaymentEventType.PAYMENT_SUCCEEDED);

        log.info("Payment with id {} has been confirmed", id);
        return PaymentDTOMapper.convertPaymentMapper(savedPayment);
    }

    private Payment findPaymentByIdOrThrow(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
