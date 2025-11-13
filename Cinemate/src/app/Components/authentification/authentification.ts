import {Component, ViewEncapsulation} from '@angular/core';
import {CommonModule} from '@angular/common';
import {User} from '../../Entities/user';
import {FormsModule} from '@angular/forms';
import {Userservice} from '../../Services/userservice';
import {Router} from '@angular/router';

@Component({
  selector: 'app-authentification',
  imports: [CommonModule, FormsModule],
  templateUrl: './authentification.html',
  styleUrl: './authentification.scss',

})
export class Authentification {
  constructor(private service:Userservice,
              private router: Router) { }
  user:User=new User();
  toasttext="";
  showToast = false;
  showToastf = false;
  rpass=""
  email=""
  password=""
  valid=true;
  activeForm: 'none' | 'login' | 'signup' = 'none';

  loginOpacity = 0;
  signupOpacity = 0;

  changeToLogin() {
    if(this.isLoginActive()){
      this.Singin()
    }
    else{
      this.activeForm = 'login';
      setTimeout(() => this.loginOpacity = 1, 400);
      this.signupOpacity = 0;
    }

  }

  changeToSignUp() {
    if(this.isSignupActive()){
      if(this.valid){
        this.service.Signup(this.user).subscribe(res=>{
          this.toasttext="Successfull registered user";
          this.showToast = true;

          // Optional: Hide toast automatically after 3 seconds
          setTimeout(() => {
            this.showToast = false;
          }, 3000);
          this.changeToLogin()
        })
      }
      else{
        alert("Please verify your informations");
      }

    }
    else{
      this.activeForm = 'signup';
      setTimeout(() => this.signupOpacity = 1, 100);
      this.loginOpacity = 0;
    }


  }

  hideAll() {
    this.loginOpacity = 0;
    this.signupOpacity = 0;
    setTimeout(() => this.activeForm = 'none', 500);
  }

  isLoginActive() {
    return this.activeForm === 'login';

  }

  isSignupActive() {
    return this.activeForm === 'signup';
  }

  checkEmail(){
    this.service.CheckEmail(this.user.email).subscribe(res=>{
      if(res==true){
        this.showToastf = true;
        this.toasttext="Email already exists";
        this.valid=false;
        setTimeout(() => {
          this.showToastf = false;
        }, 3000);
      }
      else{
        this.valid=true
      }
    })
  }

  checkCin(){
    this.service.CheckCin(this.user.cin).subscribe(res=>{
      if(res==true){
        this.showToastf = true;
        this.toasttext="Cin already exists";
        this.valid=false;
        setTimeout(() => {
          this.showToastf = false;
        }, 3000);
      }
      else{
        this.valid=true
      }
    })
  }

  checkPass(){
    if(this.user.password==this.rpass){
      this.valid=true;
    }
    else{
      this.showToastf = true;
      this.toasttext="two passwords do not match";
      this.valid=false;
      setTimeout(() => {
        this.showToastf = false;
      }, 3000);
    }
  }

  Singin(){
    this.service.SignIn(this.email,this.password).subscribe(res=>{

      if(res == null){
        this.showToastf = true;
        this.toasttext="Email or password incorrect";
        setTimeout(() => {
          this.showToastf = false;
        }, 3000);
      }
      else{
        sessionStorage.setItem('token',res.token);
        sessionStorage.setItem('email',res.user.email);
        console.log(res)
        this.router.navigate(['/cinemate//home']);

      }
    })
  }

}
