
package com.assetflow.controller;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.assetflow.entity.Asset;
import com.assetflow.service.AssetService;

@Controller
public class ReportController {

    private final AssetService assetService;

    public ReportController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping("/reports/assets")
    public String assetInventoryReport(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            Model model) {

        List<Asset> assets = assetService.searchAssets(keyword, category, status);

        List<String> categories = assetService.getAllAssets()
                .stream()
                .map(Asset::getCategory)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .toList();

        model.addAttribute("assets", assets);
        model.addAttribute("categories", categories);
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);

        return "reports/asset-inventory";
    }
    


}
