package Spring.security.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CropDetailsController {

    @GetMapping("/hello")
    public String getHello() {
        return "Hello welcome to spring Security...";
    }

    @GetMapping("/crop_details")
    public String cropDetails() {
        return "Hello. welcome to Crop Details Application...";
    }
}
