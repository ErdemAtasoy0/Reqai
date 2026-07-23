//Projende ekstra not olarak istenen,
//her bir görev için AI'nin üreteceği test senaryolarını tutacak tablo.
package com.company.reqai.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "test_scenarios")
public class TestScenario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String description;

    // Bu test senaryosu hangi göreve ait?
    @ManyToOne
    @JoinColumn(name = "task_id")
    @JsonIgnore
    private Task task;

    // Getter ve Setter metotları
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Task getTask() { return task; }
    public void setTask(Task task) { this.task = task; }
}