import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { Customer } from '../../models/customer.model';

@Component({
  selector: 'app-customer-registration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customer-registration.component.html',
  styleUrls: ['./customer-registration.component.css']
})
export class CustomerRegistrationComponent {
  customer: Customer = {
    customerid: 0,
    firstName: '',
    lastName: '',
    age: 0,
    mobileNumber: '',
    address: {
      addressId: 0,
      area: '',
      city: '',
      state: '',
      country: '',
      pincode: ''
    },
    email: '',
    password: ''
  };

  showOtpForm:Boolean=false;
  otp:string = "";

  constructor(private authService: AuthService, private router: Router) { }

  onSubmit(): void {
    this.authService.sendOtp({email:this.customer.email}).subscribe((data)=>{
      if(this.customer.age<0) {
        alert('Customer age should be greater than 0');
      }
      this.showOtpForm=true;
      this.otp="";
      localStorage.setItem("otp",data.otp);
    })
  }

  signup(){
    if(!this.otp || this.otp?.length<6){
      alert("Please enter valid OTP");
      return;
      
    }

    if(this.otp != localStorage.getItem("otp")){
      alert("Incorrect OTP");
      return;
    }
    localStorage.removeItem("otp");
    this.authService.registerCustomer(this.customer).subscribe({
      next: () => {
        alert('Customer registered successfully! Please login to continue.');
        this.router.navigate(['/customer/login']);
      },
      error: (error) => {
        alert('Error registering customer. Please verify your details.');
        console.error('Registration error:', error);
      }
    });
  }
}