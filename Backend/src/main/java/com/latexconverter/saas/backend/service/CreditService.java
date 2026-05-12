package com.latexconverter.saas.backend.service;

import org.springframework.stereotype.Service;

@Service
public class CreditService {

    public int estimateCredit(int pageCount, boolean scanMode) {
        return scanMode ? pageCount * 3 : pageCount;
    }
}
