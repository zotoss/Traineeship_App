package myy803.traineeship_app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="evaluations")
public class Evaluation {
	@Id
	@Column(name="id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Enumerated(EnumType.STRING)
    @Column(name="evaluation_type")
    private EvaluationType evaluationType;
	
	@Column(name="motivation")
	private int motivation;
	
	@Column(name="efficiency")
	private int efficiency;
	
	@Column(name="effectiveness")
	private int effectiveness;
	
	@Column(name="facilities")
	private Integer facilities;

	@Column(name="guidance")
	private Integer guidance;
	
	public int getFacilities() {
	    return facilities;
	}

	public void setFacilities(int facilities) {
	    this.facilities = facilities;
	}

	public int getGuidance() {
	    return guidance;
	}

	public void setGuidance(int guidance) {
	    this.guidance = guidance;
	}
	
	public int getMotivation() {
	    return motivation;
	}

	public int getEfficiency() {
	    return efficiency;
	}

	public int getEffectiveness() {
	    return effectiveness;
	}

	public void setMotivation(int motivation) {
	    this.motivation = motivation;
	}

	public void setEfficiency(int efficiency) {
	    this.efficiency = efficiency;
	}

	public void setEffectiveness(int effectiveness) {
	    this.effectiveness = effectiveness;
	}
	
	public EvaluationType getEvaluationType() {
	    return evaluationType;
	}

	public void setEvaluationType(EvaluationType evaluationType) {
	    this.evaluationType = evaluationType;
	}
	
	
}
