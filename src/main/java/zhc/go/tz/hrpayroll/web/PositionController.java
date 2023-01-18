package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.position.PositionRequestDto;
import zhc.go.tz.hrpayroll.dto.position.PositionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Position;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.PositionService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.PositionApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class PositionController implements PositionApi {

    @Autowired
    private PositionService myService;

    @Autowired
    private Mapper mapper;

    @Autowired
    private Generics generics;

    @Autowired
    private Commons commons;

    @Autowired
    private UserLogService logService;

    @Autowired
    private HttpServletRequest http;

    @Override
    public ResponseEntity<PositionResponseDto> Create(PositionRequestDto request) {
        Position p = new Position();
        p.setPositionName(request.getPositionName());
        p.setCreatedBy(p.getCreatedBy());
        p.setCreatedDate(LocalDate.now());
        myService.Save(p);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Position with the ID " + p.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        PositionResponseDto response = commons.GeneratePositionResponse(p);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<PositionResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<Position> position  = myService.GetAll(pageRequest);
        List<PositionResponseDto> response = new ArrayList<>();
        for(Position p : position){
            PositionResponseDto resp = commons.GeneratePositionResponse(p);
            response.add(resp);
        }

        GenericResponse<List<PositionResponseDto>> p = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        p.setTotalItems(total);
        p.setTotalPages(generics.GetTotalNumberOfPages(total));
        p.setData(response);
        return ResponseEntity.ok(p);
    }

    @Override
    public ResponseEntity<PositionResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<Position> position = myService.GetById(id);

        if(!position.isPresent()){
            throw  new ResourceNotFoundException("Position with provided ID [" + id + "] does not exist.");
        }

        Position p = position.get();
        PositionResponseDto response = commons.GeneratePositionResponse(p);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> Update(PositionRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<Position> position = myService.GetById(id);

        if(!position.isPresent()){
            throw  new ResourceNotFoundException("Position with provided ID [" + id + "] does not exist.");
        }

        Position p = position.get();
        p.setPositionName(request.getPositionName());
        p.setLastModifiedBy(request.getCreatedBy());
        p.setLastModifiedDate(LocalDate.now());
        myService.Save(p);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Position with the ID " + p.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        PositionResponseDto response = commons.GeneratePositionResponse(p);
        return ResponseEntity.ok(response);
    }
}
