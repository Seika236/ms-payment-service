package com.example.payment_service.services;

import com.example.payment_service.DTO.AuditPaymentDTO;
import com.example.payment_service.entities.AuditPaymentEntity;
import com.example.payment_service.entities.ProcessEventEntity;
import com.example.payment_service.interfaces.AuditServiceInterface;
import com.example.payment_service.mappers.AuditPaymentDTOMapper;
import com.example.payment_service.repositories.AuditPaymentRepository;
import com.example.payment_service.repositories.ProcessEventRepository;
import com.example.shared.PaymentEvent;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AuditService implements AuditServiceInterface {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final AuditPaymentRepository auditPaymentRepository;
    private final ProcessEventRepository processEventRepository;

    @Override
    public List<AuditPaymentDTO> getPaymentAuditByPaymentId(Long paymentId) {
        return auditPaymentRepository
                .findAllByPaymentId(paymentId)
                        .stream()
                        .toList();
    }

    @Override
    public List<AuditPaymentDTO> getAllPaymentAudits() {
        return auditPaymentRepository.findAll()
                .stream()
                .map(AuditPaymentDTOMapper::convertAuditPaymentMapper)
                .toList();
    }

    @Override
    @Transactional
    public void savePaymentAudit(PaymentEvent paymentEvent) {
        if (processEventRepository.existsByEventId((paymentEvent.event_id()))) {
            logger.warn("Payment event with id {} already exists", paymentEvent.event_id());
            throw new RuntimeException("payment event not found");
        }

        var audit = new AuditPaymentEntity(paymentEvent);
        var processEvent = new ProcessEventEntity(paymentEvent.event_id());
        processEventRepository.save(processEvent);
        auditPaymentRepository.save(audit);

        logger.info("Payment audit with id {} has been saved", paymentEvent.id());
    }
}
