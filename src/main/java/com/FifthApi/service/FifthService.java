package com.FifthApi.service;

import com.FifthApi.entity.Registrationf;
import com.FifthApi.entity.User;
import com.FifthApi.exception.ResourceNotFound;
import com.FifthApi.payload.RegistrationfDto;
import com.FifthApi.repository.FifthRepository;
import com.FifthApi.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class FifthService {
    private ModelMapper modelMapper;
    private FifthRepository fr;
    private PasswordEncoder ps;
    private UserRepository ur;

    public FifthService(ModelMapper modelMapper, FifthRepository fr, PasswordEncoder ps, UserRepository ur) {
        this.modelMapper = modelMapper;
        this.fr = fr;

        this.ps = ps;
        this.ur = ur;
    }

//    public Registrationf convertDtoToEntity(RegistrationfDto reg)
//    {
//        Registrationf dummy = new Registrationf();
//        dummy.setName(reg.getName());
//        dummy.setEmail(reg.getEmail());
//        Registrationf save = fr.save(dummy);
//        RegistrationfDto dummy2=new RegistrationfDto();
//        dummy2.setEmail(save.getEmail());
//        dummy2.setName(save.getName());
//        return dummy2;
//        return modelMapper.map(reg, Registrationf.class);
//    }
//    public RegistrationfDto convertEntityToDto(Registrationf regt)
//    {
//        return modelMapper.map(regt, RegistrationfDto.class);
//    }

    public RegistrationfDto saveReg(RegistrationfDto reg)
    {

        Registrationf registrationf = convertDtoToEntity(reg);
       // PasswordEncoder.encode(reg.);
        Registrationf save = fr.save(registrationf);
        return convertEntityToDto(save);
    }
    public User saveUserReg(User reg)
    {
        String hashPassword=BCrypt.hashpw(reg.getPassword(),BCrypt.gensalt(10));
       // String encodedPassword = ps.encode(reg.getPassword());
        //reg.setPassword(encodedPassword);
        reg.setPassword(hashPassword);
        User save = ur.save(reg);
        return save;
    }
    public RegistrationfDto convertEntityToDto(Registrationf r)
    {
        return modelMapper.map(r,RegistrationfDto.class);
    }
    public Registrationf convertDtoToEntity(RegistrationfDto dto)
    {
        return modelMapper.map(dto, Registrationf.class);
    }

//   public Registrationf getRegById(long id)
//   {
//       Registrationf fre=fr.findById(id)
//               .orElseThrow(
//                       ()->new ResourceNotFound("No Record Found for id:"+id)
//               );
//       return fre;
//   }
    public Registrationf getRegById(long id)
    {
        Registrationf ret=fr.findById(id)
//                .orElseThrow(
//                        ()->new ResourceNotFound("No id present for :"+id)
//                );
                .orElseThrow(
                        ()->new ResourceNotFound("No id Present for for for:"+id)
                );
        return ret;
    }
}

