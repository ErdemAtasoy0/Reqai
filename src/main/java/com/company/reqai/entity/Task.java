// Yapay zekanın gereksinimden çıkaracağı, efor ve
// öncelik atayacağı geliştirme görevleri bu tabloda duracak.
package com.company.reqai.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String priorityLevel;
    private Integer storyPoints;

    // Bu görev hangi gereksinime ait?
    @ManyToOne
    @JoinColumn(name = "requirement_id")
    @JsonIgnore
    private Requirement requirement;

    // Bir görevin birden fazla test senaryosu olabilir
    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL)
    private List<TestScenario> testScenarios;

    // Getter ve Setter metotları
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(String priorityLevel) { this.priorityLevel = priorityLevel; }
    public Integer getStoryPoints() { return storyPoints; }
    public void setStoryPoints(Integer storyPoints) { this.storyPoints = storyPoints; }
    public Requirement getRequirement() { return requirement; }
    public void setRequirement(Requirement requirement) { this.requirement = requirement; }
    public List<TestScenario> getTestScenarios() { return testScenarios; }
    public void setTestScenarios(List<TestScenario> testScenarios) { this.testScenarios = testScenarios; }
}