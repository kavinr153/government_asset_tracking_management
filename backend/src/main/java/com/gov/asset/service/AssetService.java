package com.gov.asset.service;

import com.gov.asset.model.Asset;
import com.gov.asset.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetService {
    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private AssetLogService assetLogService;

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset registerAsset(Asset asset) {
        Asset saved = assetRepository.save(asset);
        assetLogService.logAction("REGISTERED", saved, null, saved.getStatus(), "ADMIN");
        return saved;
    }

    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    public List<Asset> getAssetsByClient(String clientId) {
        return assetRepository.findByClientId(clientId);
    }

    public List<Asset> getAssetsByDepartment(String deptName) {
        return assetRepository.findByDepartmentName(deptName);
    }

    public Asset updateStatus(Long id, String status) {
        Asset asset = assetRepository.findById(id).orElseThrow();
        String oldStatus = asset.getStatus();
        asset.setStatus(status);
        Asset saved = assetRepository.save(asset);
        assetLogService.logAction("STATUS_CHANGED", saved, oldStatus, status, "ADMIN");
        return saved;
    }
}
