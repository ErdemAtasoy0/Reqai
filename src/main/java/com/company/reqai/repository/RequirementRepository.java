//Bu arayüz, müşterinin sisteme yüklediği o uzun ve karmaşık ham metinleri
// (TXT dosyasının içeriğini) veritabanına kaydetmekten sorumludur.
// Ayrıca, daha önce yapılmış eski analizleri listelemek istediğimizde verileri
// bize getirecek olan "ana depo" sorumlusudur.

package com.company.reqai.repository;

import com.company.reqai.entity.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirementRepository extends JpaRepository<Requirement, Long> {
}