package bt.edu.gcit.usermicroservice.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bt.edu.gcit.usermicroservice.dao.RoleDAO;
import bt.edu.gcit.usermicroservice.entity.Role;


@Service 
public class RoleServiceImp1 implements RoleService{
    private RoleDAO roleDAO;

    @Autowired
    public RoleServiceImp1(RoleDAO roleDAO) {
        this.roleDAO = roleDAO;
    }
    @Transactional
    @Override
    public void addRole(Role role) {
        // TODO Auto-generated method stub
        roleDAO.addRole(role);
    }
}