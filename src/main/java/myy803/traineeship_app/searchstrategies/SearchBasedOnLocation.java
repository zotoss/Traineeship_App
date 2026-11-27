package myy803.traineeship_app.searchstrategies;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.traineeship_app.domain.Company;
import myy803.traineeship_app.domain.Student;
import myy803.traineeship_app.domain.TraineeshipPosition;
import myy803.traineeship_app.mappers.CompanyMapper;


@Component

public class SearchBasedOnLocation extends AbstractPositionsSearchTemplate {

	@Autowired
	private CompanyMapper companyMapper;
	

	
	@Override
	protected List<TraineeshipPosition> findMatchingPositions(Student applicant) {
        Set<TraineeshipPosition> matchingPositionsSet = new HashSet<>();

		List<Company> companies = companyMapper.findByCompanyLocation(
				applicant.getPreferredLocation()
				);
		
		for(Company company : companies)
			matchingPositionsSet.addAll(company.getAvailablePositions());
		
		return new ArrayList<TraineeshipPosition>(matchingPositionsSet);
	}

}