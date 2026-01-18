package gr.uniwa.ice.jobsrest.soap;

import gr.uniwa.ice.jobsrest.db.JobDAO;
import gr.uniwa.ice.jobsrest.entity.Job;
import java.util.List;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService // Δηλώνει ότι αυτή η κλάση είναι SOAP Service
public class JobService {

    private JobDAO jobDAO;
    
    
    public JobService() {
        this.jobDAO = new JobDAO();
    }


    @WebMethod // Δηλώνει ότι αυτή η μέθοδος είναι προσβάσιμη μέσω SOAP
    public List<Job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

    @WebMethod
    public String addJob(Job job) {
        boolean success = jobDAO.addJob(job);
        return success ? "Job Added Successfully" : "Failed to Add Job";
    }
}