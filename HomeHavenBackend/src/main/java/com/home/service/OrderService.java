package com.home.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.dto.OrderDto;
import com.home.entity.Address;
import com.home.entity.Cart;
import com.home.entity.Orders;
import com.home.entity.Product;
import com.home.entity.Users;
import com.home.enumm.Avability;
import com.home.repository.AddressRepo;
import com.home.repository.CartRepo;
import com.home.repository.OrderRepo;
import com.home.repository.ProductRepo;
import com.home.repository.UserRepo;

@Service
public class OrderService 
{
	@Autowired
	CartRepo cartRepo;
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	ProductRepo productRepo;
	
	@Autowired
	AddressRepo addressRepo;
	
	@Autowired
	OrderRepo repo;

	public boolean placeOrder(Long AddressId,String useremail)
	{	
		Users user=userRepo.findByEmail(useremail);
		
		Address add = addressRepo.findByaddressID(AddressId).get();
		List <Cart> carts=cartRepo.findByUserId(user.getId()).get();
		
		try
		{
			for(Cart c : carts)
			{
				int cartQty=c.getQty();
				List<Product> products=c.getProducts();
				System.out.println("LLLLLLLL");
				for(Product p : products)
				{
					if(cartQty > p.getQty())
					{
						System.out.println(cartQty+"  "+p.getQty());
						throw new Exception("Tu Late Hogya Bhai");
					}
					
					repo.save(new Orders(user, add, p, "Placed", LocalDate.now(),c.getQty()));
					p.setQty(p.getQty()-cartQty);
					if(p.getQty()>0)
					{
						p.setAvailable(Avability.AVAILABLE);
					}
					else
					{
						p.setAvailable(Avability.NOTAVAILABLE);
					}
					
					productRepo.save(p);
					c.getProducts().clear();
					cartRepo.save(c);
					cartRepo.delete(c);
					break;
				}	
			}
		}
		catch(Exception e)
		{
			return false;
		}
		return true;
	}

	public boolean placeOrderDirect(OrderDto orderDto,String email) 
	{
		
		Address address=addressRepo.findByaddressID(orderDto.getAddressId()).get();
		Product product=productRepo.findByProductId(orderDto.getProductId()).get();
		Users user=userRepo.findByEmail(email);
		
		try
		{
			if(orderDto.getQty() > product.getQty())
			{
				System.out.println("sksaksndaskljnaslknk");
				throw new Exception("Bhai Qty jyada hogyi hain");
			}
			
			repo.save(new Orders(user,address,product,"PLACED",LocalDate.now(),orderDto.getQty()));
			product.setQty(product.getQty()-orderDto.getQty());
			if(product.getQty()==0)
			{
				product.setAvailable(Avability.NOTAVAILABLE);
			}
			productRepo.save(product);
			
		}
		catch(Exception e)
		{
			return false;
		}
		return true;
	}

}
