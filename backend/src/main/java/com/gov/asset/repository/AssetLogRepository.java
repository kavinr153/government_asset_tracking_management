package com.gov.asset.repository;

import com.gov.asset.model.AssetLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssetLogRepository extends JpaRepository<AssetLog, Long> {
    List<AssetLog> findAllByOrderByTimestampDesc();
    List<AssetLog> findByAssetIdContainingIgnoreCaseOrderByTimestampDesc(String assetId);
    List<AssetLog> findByClientIdContainingIgnoreCaseOrderByTimestampDesc(String clientId);
}
