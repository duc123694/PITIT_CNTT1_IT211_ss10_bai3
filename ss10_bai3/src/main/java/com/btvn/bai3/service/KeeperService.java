package com.btvn.bai3.service;

import com.btvn.bai3.dto.KeeperRequest;
import com.btvn.bai3.entity.WarehouseKeeper;
import com.btvn.bai3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KeeperService {

    private final WarehouseKeeperRepository keeperRepository;

    public WarehouseKeeper create(KeeperRequest request) {

        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();

        return keeperRepository.save(keeper);
    }
}