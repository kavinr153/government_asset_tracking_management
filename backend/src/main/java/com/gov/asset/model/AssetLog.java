package com.gov.asset.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "asset_logs")
public class AssetLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // ASSIGNED, STATUS_CHANGED, TRANSFERRED, REGISTERED

    private String assetId;
    private String assetName;
    private String clientName;
    private String clientId;
    private String departmentName;
    private String area;
    private String oldStatus;
    private String newStatus;
    private String performedBy;
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "asset_ref_id")
    private Asset asset;
}
