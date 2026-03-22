package com.gov.asset.controller;

import com.gov.asset.model.Asset;
import com.gov.asset.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {
    @Autowired
    private AssetService assetService;

    @GetMapping
    public List<Asset> getAll() {
        return assetService.getAllAssets();
    }

    @PostMapping
    public Asset register(@RequestBody Asset asset) {
        return assetService.registerAsset(asset);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        assetService.deleteAsset(id);
    }

    @GetMapping("/client/{clientId}")
    public List<Asset> getByClient(@PathVariable String clientId) {
        return assetService.getAssetsByClient(clientId);
    }

    @GetMapping("/dept/{deptName}")
    public List<Asset> getByDepartment(@PathVariable String deptName) {
        return assetService.getAssetsByDepartment(deptName);
    }

    @PatchMapping("/{id}/status")
    public Asset updateStatus(@PathVariable Long id, @RequestParam String status) {
        return assetService.updateStatus(id, status);
    }
}
