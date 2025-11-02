package org.example.service;

import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;

import java.util.UUID;

public interface TransactionService extends ComponentService<TransactionDto, Transaction, UUID> {
}
