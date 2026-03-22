package com.gov.asset.service;

import com.gov.asset.model.Asset;
import com.gov.asset.model.AssetLog;
import com.gov.asset.repository.AssetLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssetLogService {
    @Autowired
    private AssetLogRepository assetLogRepository;

    public List<AssetLog> getAllLogs() {
        return assetLogRepository.findAllByOrderByTimestampDesc();
    }

    public List<AssetLog> getLogsByAssetId(String assetId) {
        return assetLogRepository.findByAssetIdContainingIgnoreCaseOrderByTimestampDesc(assetId);
    }

    public List<AssetLog> getLogsByClientId(String clientId) {
        return assetLogRepository.findByClientIdContainingIgnoreCaseOrderByTimestampDesc(clientId);
    }

    public void logAction(String action, Asset asset, String oldStatus, String newStatus, String performedBy) {
        AssetLog log = new AssetLog();
        log.setAction(action);
        log.setAssetId(asset.getAssetId());
        log.setAssetName(asset.getAssetName());
        log.setClientName(asset.getClientName());
        log.setClientId(asset.getClientId());
        log.setDepartmentName(asset.getDepartment() != null ? asset.getDepartment().getName() : "N/A");
        log.setArea(asset.getArea());
        log.setOldStatus(oldStatus);
        log.setNewStatus(newStatus);
        log.setPerformedBy(performedBy);
        log.setTimestamp(LocalDateTime.now());
        log.setAsset(asset);
        assetLogRepository.save(log);
    }
}
