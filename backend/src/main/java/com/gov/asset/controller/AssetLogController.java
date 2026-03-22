package com.gov.asset.controller;

import com.gov.asset.model.AssetLog;
import com.gov.asset.service.AssetLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "*")
public class AssetLogController {

    @Autowired
    private AssetLogService assetLogService;

    @GetMapping
    public List<AssetLog> getAll() {
        return assetLogService.getAllLogs();
    }

    @GetMapping("/asset/{assetId}")
    public List<AssetLog> getByAsset(@PathVariable String assetId) {
        return assetLogService.getLogsByAssetId(assetId);
    }

    @GetMapping("/client/{clientId}")
    public List<AssetLog> getByClient(@PathVariable String clientId) {
        return assetLogService.getLogsByClientId(clientId);
    }
}
