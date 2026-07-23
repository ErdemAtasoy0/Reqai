//Bu sınıf, müşterinin yüklediği o metinleri ve temel iş gereksinimlerini tutacak.
package com.company.reqai.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "requirements")
public class Requirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String rawText;

    // Bir gereksinimin birden fazla alt görevi (Task) olabilir
    @OneToMany(mappedBy = "requirement", cascade = CascadeType.ALL)
    private List<Task> tasks;

    // Getter ve Setter metotları
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }
    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks; }
}