package com.demo.webappbackend; // 确认包名正确，和其他类一致

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // 必须导入该注解
import java.util.List;

@Service // 关键注解：标记为服务类，让Spring识别
public class UserService {
    @Autowired
    private UserRepository userRepository; // 同一包，无需导入UserRepository

    // 查询所有用户
    public List<User> findAllUsers() { // User同一包，无需导入
        return userRepository.findAll();
    }

    // 添加用户
    public User saveUser(User user) { // User同一包，无需导入
        return userRepository.save(user);
    }

    // 删除用户
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}