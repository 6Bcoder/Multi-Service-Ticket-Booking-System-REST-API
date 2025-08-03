package com.example.MultiServiceTicketBookingSystem.service;

import com.example.MultiServiceTicketBookingSystem.model.Train;
import com.example.MultiServiceTicketBookingSystem.repository.TrainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TrainService {

    @Autowired
    private TrainRepository trainRepository;

    public List<Train> getAvailableTrains() {
        return trainRepository.findAll();
    }

    public Optional<Train> findById(Long id) {
        return trainRepository.findById(id);
    }


    public Train save(Train train) {
        return trainRepository.save(train);
    }

    public Train update(Long id, Train updatedTrain) {
        return trainRepository.findById(id)
                .map(train -> {
                    train.setName(updatedTrain.getName());
                    train.setSource(updatedTrain.getSource());
                    train.setDestination(updatedTrain.getDestination());
                    train.setDepartureTime(updatedTrain.getDepartureTime());
                    train.setPrice(updatedTrain.getPrice());
                    return trainRepository.save(train);
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Train not found"));
    }

    public void deleteById(Long id) {
        if (!trainRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Train not found");
        }
        trainRepository.deleteById(id);
    }
}
