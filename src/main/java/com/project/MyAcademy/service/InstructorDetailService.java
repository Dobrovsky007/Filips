package com.project.MyAcademy.service;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.entity.InstructorDetail;
import com.project.MyAcademy.repository.InstructorDetailRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InstructorDetailService {

    private final InstructorDetailRepository instructorDetailRepository;
    
    public InstructorDetail getInstructorDetailById(int id){
        return instructorDetailRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO instructor detail with this id found"));
    }
    
    public InstructorDetail addInstructorDetail(InstructorDetail instructorDetail){
        return instructorDetailRepository.save(instructorDetail);
    }
    
    public InstructorDetail updateInstructorDetail(int id, InstructorDetail updatedInstructorDetail){
        return instructorDetailRepository.findById(id)
                .map(existingDetail -> {
                    existingDetail.setYoutubeChannel(updatedInstructorDetail.getYoutubeChannel());
                    existingDetail.setHobby(updatedInstructorDetail.getHobby());
                    return instructorDetailRepository.save(existingDetail);
                })
                .orElseThrow(() -> new IllegalArgumentException("NO instructor detail with this id found"));
    }
    
    public void deleteInstructorDetail(int id){
        if(!instructorDetailRepository.existsById(id)){
            throw new IllegalArgumentException("NO instructor detail with this id found");
        }
        instructorDetailRepository.deleteById(id);
    }
}
