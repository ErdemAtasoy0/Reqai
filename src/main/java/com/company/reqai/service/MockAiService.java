package com.company.reqai.service;

import com.company.reqai.entity.Requirement;
import com.company.reqai.entity.Task;
import com.company.reqai.entity.TestScenario;
import com.company.reqai.repository.RequirementRepository;
import com.company.reqai.repository.TaskRepository;
import com.company.reqai.repository.TestScenarioRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class MockAiService {

    private final RequirementRepository requirementRepository;
    private final TaskRepository taskRepository;
    private final TestScenarioRepository testScenarioRepository;

    public MockAiService(RequirementRepository requirementRepository,
                         TaskRepository taskRepository,
                         TestScenarioRepository testScenarioRepository) {
        this.requirementRepository = requirementRepository;
        this.taskRepository = taskRepository;
        this.testScenarioRepository = testScenarioRepository;
    }

    public Requirement analyzeRequirement(String rawText) {

        // 1. Ana metni kaydet
        Requirement requirement = new Requirement();
        requirement.setRawText(rawText);
        Requirement savedReq = requirementRepository.save(requirement);

        // ==========================================
        // GÖREV 1: User Authentication & Account Management
        // ==========================================
        Task t1 = new Task();
        t1.setTitle("User Authentication & Account Management");
        t1.setPriorityLevel("High");
        t1.setStoryPoints(5);
        t1.setRequirement(savedReq);
        taskRepository.save(t1);

        TestScenario t1_s1 = new TestScenario();
        t1_s1.setDescription("Geçerli e-posta ve şifre ile sisteme güvenli giriş yapılabilmelidir.");
        t1_s1.setTask(t1);
        testScenarioRepository.save(t1_s1);

        TestScenario t1_s2 = new TestScenario();
        t1_s2.setDescription("Şifremi unuttum butonuna basıldığında e-postaya sıfırlama linki gitmelidir.");
        t1_s2.setTask(t1);
        testScenarioRepository.save(t1_s2);

        TestScenario t1_s3 = new TestScenario();
        t1_s3.setDescription("Yeni hesap oluşturulurken e-posta doğrulaması (verification) yapılmalıdır.");
        t1_s3.setTask(t1);
        testScenarioRepository.save(t1_s3);

        t1.setTestScenarios(Arrays.asList(t1_s1, t1_s2, t1_s3));

        // ==========================================
        // GÖREV 2: Product Catalog & Advanced Search
        // ==========================================
        Task t2 = new Task();
        t2.setTitle("Product Catalog & Advanced Search");
        t2.setPriorityLevel("Medium");
        t2.setStoryPoints(3);
        t2.setRequirement(savedReq);
        taskRepository.save(t2);

        TestScenario t2_s1 = new TestScenario();
        t2_s1.setDescription("Ürün listesinde isim, açıklama, aylık fiyat ve kampanya bilgileri eksiksiz görünmelidir.");
        t2_s1.setTask(t2);
        testScenarioRepository.save(t2_s1);

        TestScenario t2_s2 = new TestScenario();
        t2_s2.setDescription("Arama çubuğuna ürün ismi yazıldığında sonuçlar anlık olarak filtrelenmelidir.");
        t2_s2.setTask(t2);
        testScenarioRepository.save(t2_s2);

        TestScenario t2_s3 = new TestScenario();
        t2_s3.setDescription("Kategori filtresi seçildiğinde sadece o kategoriye ait ürünler listelenmelidir.");
        t2_s3.setTask(t2);
        testScenarioRepository.save(t2_s3);

        t2.setTestScenarios(Arrays.asList(t2_s1, t2_s2, t2_s3));

        // ==========================================
        // GÖREV 3: Shopping Cart Operations
        // ==========================================
        Task t3 = new Task();
        t3.setTitle("Shopping Cart Operations");
        t3.setPriorityLevel("Medium");
        t3.setStoryPoints(3);
        t3.setRequirement(savedReq);
        taskRepository.save(t3);

        TestScenario t3_s1 = new TestScenario();
        t3_s1.setDescription("Sepetteki ürün adedi artırıldığında veya azaltıldığında toplam fiyat güncellenmelidir.");
        t3_s1.setTask(t3);
        testScenarioRepository.save(t3_s1);

        TestScenario t3_s2 = new TestScenario();
        t3_s2.setDescription("Sepetten tekil ürün silme işlemi sorunsuz çalışmalıdır.");
        t3_s2.setTask(t3);
        testScenarioRepository.save(t3_s2);

        TestScenario t3_s3 = new TestScenario();
        t3_s3.setDescription("Sepeti temizle butonuna basıldığında tüm ürünler silinmeli ve tutar 0 olmalıdır.");
        t3_s3.setTask(t3);
        testScenarioRepository.save(t3_s3);

        t3.setTestScenarios(Arrays.asList(t3_s1, t3_s2, t3_s3));

        // ==========================================
        // GÖREV 4: Order Management & Tracking
        // ==========================================
        Task t4 = new Task();
        t4.setTitle("Order Management & Tracking");
        t4.setPriorityLevel("High");
        t4.setStoryPoints(5);
        t4.setRequirement(savedReq);
        taskRepository.save(t4);

        TestScenario t4_s1 = new TestScenario();
        t4_s1.setDescription("Sepetteki ürünlerle başarılı bir şekilde sipariş oluşturulabilmelidir.");
        t4_s1.setTask(t4);
        testScenarioRepository.save(t4_s1);

        TestScenario t4_s2 = new TestScenario();
        t4_s2.setDescription("Sipariş tamamlandıktan sonra ekrana onay (confirmation) numarası gelmelidir.");
        t4_s2.setTask(t4);
        testScenarioRepository.save(t4_s2);

        TestScenario t4_s3 = new TestScenario();
        t4_s3.setDescription("Kullanıcı, geçmiş siparişlerini ve anlık sipariş durumlarını görüntüleyebilmelidir.");
        t4_s3.setTask(t4);
        testScenarioRepository.save(t4_s3);

        t4.setTestScenarios(Arrays.asList(t4_s1, t4_s2, t4_s3));

        // ==========================================
        // GÖREV 5: Payment Integration
        // ==========================================
        Task t5 = new Task();
        t5.setTitle("Payment Integration");
        t5.setPriorityLevel("High");
        t5.setStoryPoints(8);
        t5.setRequirement(savedReq);
        taskRepository.save(t5);

        TestScenario t5_s1 = new TestScenario();
        t5_s1.setDescription("Kredi kartı ve banka kartı numaraları girilirken format doğrulaması (validation) yapılmalıdır.");
        t5_s1.setTask(t5);
        testScenarioRepository.save(t5_s1);

        TestScenario t5_s2 = new TestScenario();
        t5_s2.setDescription("Ödeme başarısız olduğunda kullanıcıya anlaşılır bir hata mesajı gösterilmelidir.");
        t5_s2.setTask(t5);
        testScenarioRepository.save(t5_s2);

        t5.setTestScenarios(Arrays.asList(t5_s1, t5_s2));

        // ==========================================
        // GÖREV 6: Automated Notification System
        // ==========================================
        Task t6 = new Task();
        t6.setTitle("Automated Notification System");
        t6.setPriorityLevel("Low");
        t6.setStoryPoints(2);
        t6.setRequirement(savedReq);
        taskRepository.save(t6);

        TestScenario t6_s1 = new TestScenario();
        t6_s1.setDescription("Yeni hesap oluşturulduğunda veya şifre sıfırlandığında e-posta tetiklenmelidir.");
        t6_s1.setTask(t6);
        testScenarioRepository.save(t6_s1);

        TestScenario t6_s2 = new TestScenario();
        t6_s2.setDescription("Sipariş ve ödeme başarıyla tamamlandığında fatura ve detaylar e-posta atılmalıdır.");
        t6_s2.setTask(t6);
        testScenarioRepository.save(t6_s2);

        t6.setTestScenarios(Arrays.asList(t6_s1, t6_s2));

        // ==========================================
        // GÖREV 7: Customer Profile Management
        // ==========================================
        Task t7 = new Task();
        t7.setTitle("Customer Profile Management");
        t7.setPriorityLevel("Medium");
        t7.setStoryPoints(3);
        t7.setRequirement(savedReq);
        taskRepository.save(t7);

        TestScenario t7_s1 = new TestScenario();
        t7_s1.setDescription("Kullanıcılar profil sayfasından kişisel bilgilerini ve iletişim tercihlerini güncelleyebilmelidir.");
        t7_s1.setTask(t7);
        testScenarioRepository.save(t7_s1);

        TestScenario t7_s2 = new TestScenario();
        t7_s2.setDescription("Şifre değiştirme işlemi mevcut şifre doğrulaması yapılarak tamamlanmalıdır.");
        t7_s2.setTask(t7);
        testScenarioRepository.save(t7_s2);

        t7.setTestScenarios(Arrays.asList(t7_s1, t7_s2));

        // ==========================================
        // GÖREV 8: Non-Functional & Security Requirements
        // ==========================================
        Task t8 = new Task();
        t8.setTitle("System Security & Audit Logging");
        t8.setPriorityLevel("Medium");
        t8.setStoryPoints(5);
        t8.setRequirement(savedReq);
        taskRepository.save(t8);

        TestScenario t8_s1 = new TestScenario();
        t8_s1.setDescription("Girdi formlarında sunucu taraflı validasyon yapılmalı ve hatalar kullanıcıya anlamlı mesajlarla gösterilmelidir.");
        t8_s1.setTask(t8);
        testScenarioRepository.save(t8_s1);

        TestScenario t8_s2 = new TestScenario();
        t8_s2.setDescription("Sistemdeki tüm kritik işlemler (giriş, sipariş, ödeme vb.) audit (denetim) log tablolarına kaydedilmelidir.");
        t8_s2.setTask(t8);
        testScenarioRepository.save(t8_s2);

        t8.setTestScenarios(Arrays.asList(t8_s1, t8_s2));

        // ==========================================
        // Ana Gereksinime Tüm Görevleri Bağla
        // ==========================================
        savedReq.setTasks(Arrays.asList(t1, t2, t3, t4, t5, t6, t7, t8));

        return savedReq;
    }

    public List<Requirement> getAllHistory() {
        return requirementRepository.findAll();
    }

    public void deleteRequirement(Long id) {
        requirementRepository.deleteById(id);
    }
    public void deleteAllHistory() {
        // İlişkili tabloları patlatmamak için önce alt görevleri ve testleri silebilir
        // veya cascade ayarlarını kullanabiliriz. En garantisi:
        requirementRepository.deleteAll();
    }

}