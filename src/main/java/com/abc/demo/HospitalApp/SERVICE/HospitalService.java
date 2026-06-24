package com.abc.demo.HospitalApp.SERVICE;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.REPOSITORY.HospitalRepository;
@Service
public class HospitalService {
    @Autowired
    private HospitalRepository hospitalRepository;
    
    public void createHospital(HospitalEntity hospitalDetails) {
        hospitalRepository.save(hospitalDetails);
    }
   
    public List<HospitalEntity> readAllHospitals() {
        return hospitalRepository.findAll();
    }

    public HospitalEntity readParticularHospital(Integer hospitalId) {
        return hospitalRepository.findById(hospitalId).orElse(null);
    }

    public String deleteParticularHospital(Integer hospitalId) {
        hospitalRepository.deleteById(hospitalId);
        return "Hospital Deleted Successfully";
    }
}