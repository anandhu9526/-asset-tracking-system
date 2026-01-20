package com.example.sinro.service;

import com.example.sinro.exception.ResourceNotFoundException;
import com.example.sinro.model.Asset;
import com.example.sinro.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id: " + id));
    }

    public Asset updateAsset(Long id, Map<String, Object> updates) {
        Asset asset = getAssetById(id);

        if (updates.containsKey("name")) {
            asset.setName((String) updates.get("name"));
        }
        if (updates.containsKey("type")) {
            asset.setType((String) updates.get("type"));
        }
        if (updates.containsKey("serialNumber")) {
            asset.setSerialNumber((String) updates.get("serialNumber"));
        }

        return assetRepository.save(asset);
    }

    public void deleteAsset(Long id) {
        Asset asset = getAssetById(id);
        assetRepository.delete(asset);
    }
}
