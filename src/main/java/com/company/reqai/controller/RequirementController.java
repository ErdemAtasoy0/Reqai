package com.company.reqai.controller;

import com.company.reqai.entity.Requirement;
import com.company.reqai.service.MockAiService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/requirements")
@CrossOrigin(origins = "*") // Angular'dan gelen isteklere izin veriyoruz
public class RequirementController {

    private final MockAiService mockAiService;

    // Servisimizi Controller'a enjekte ediyoruz
    public RequirementController(MockAiService mockAiService) {
        this.mockAiService = mockAiService;
    }

    // 1. Kapı: JSON olarak metin alan metodumuz
    @PostMapping("/analyze")
    public ResponseEntity<Requirement> analyze(@RequestBody Map<String, String> request) {
        String rawText = request.get("rawText");
        Requirement result = mockAiService.analyzeRequirement(rawText);
        return ResponseEntity.ok(result);
    }

    // 2. Kapı: TXT Dosyası (File Upload) alan metodumuz
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Requirement> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Yüklenen dosyanın içindeki baytları normal metne çeviriyoruz
            String rawText = new String(file.getBytes(), StandardCharsets.UTF_8);

            // Okuduğumuz metni servise yolluyoruz
            Requirement result = mockAiService.analyzeRequirement(rawText);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // 3. Kapı: Geçmiş analizleri listeleyen GET metodumuz
    @GetMapping("/history")
    public ResponseEntity<List<Requirement>> getAnalysisHistory() {
        try {
            List<Requirement> historyData = mockAiService.getAllHistory();
            return ResponseEntity.ok(historyData);

        } catch (Exception e) {
            System.err.println("Geçmiş çekilirken hata: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    // 4. Kapı: ID'ye göre analizi silen DELETE metodumuz
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnalysis(@PathVariable Long id) {
        try {
            mockAiService.deleteRequirement(id);
            return ResponseEntity.ok().build(); // 200 OK (Başarıyla silindi)
        } catch (Exception e) {
            System.err.println("Silme işlemi sırasında hata: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    // 5. Kapı: TÜM geçmişi silen DELETE metodumuz (Düzeltildi)
    @DeleteMapping("/history/all")
    public ResponseEntity<Void> deleteAllHistory() {
        try {
            mockAiService.deleteAllHistory();
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            System.err.println("Tüm geçmiş silinirken hata: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}