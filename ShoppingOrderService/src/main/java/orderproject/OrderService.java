package orderproject;

import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrderService {

    @Autowired
    private OrderRepository repo;

   
    public List<OrderDetails> listAll() {
        return repo.findAll();
    }

   
    public void save(OrderDetails orderDetails) {
        repo.save(orderDetails);
    }

 
    public OrderDetails get(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

