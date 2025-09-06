package com.example.demo.domain.service;

import com.example.demo.domain.dto.MemoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;


@Service
public interface MemoService {


    @Transactional(rollbackFor = SQLException.class, transactionManager = "jpaTransactionManager")
    Long addMemoTx(MemoDto dto) throws Exception ;
}
