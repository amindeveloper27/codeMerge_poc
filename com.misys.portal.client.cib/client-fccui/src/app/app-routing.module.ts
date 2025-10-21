import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { ClientLoginComponent } from './client/common/component/client-login/client-login.component';
import { ClientLogoutComponent } from './client/common/component/client-logout/client-logout.component';
import { ClientViewComponent } from './client/common/components/client-view/client-view.component';
import { ClientTermsAndConditionComponent } from './client/common/component/client-terms-and-condition/client-terms-and-condition.component';
import { ClientVascoStepOneComponent } from './client/common/component/client-vasco-step-one/client-vasco-step-one.component';
import { ClientVascoStepThreeComponent } from './client/common/component/client-vasco-step-three/client-vasco-step-three.component';
import { ClientVascoStepTwoComponent } from './client/common/component/client-vasco-step-two/client-vasco-step-two.component';
import { ClientTermAndConditionDetailsComponent } from './client/common/component/client-term-and-condition-details/client-term-and-condition-details.component';
import { AuthGuard, TermsAndConditionComponent } from 'fccui';
import { ClientReviewScreenComponent } from './client/common/component/client-review-screen/client-review-screen.component';
import { ClientAccountDetailsComponent } from './client/common/components/client-account-details/client-account-details.component';
import { ClientViewAdvicesComponent } from './client/common/components/client-view-advices/client-view-advices.component';

const routes: Routes = [
  {
    path: 'login',
    component: ClientLoginComponent,
    data: {title: 'loginTitle'}
  },
  {
    path: 'logout',
    component: ClientLogoutComponent,
    data: {title: 'logoutTitle'}
  },
  {
    path: 'reviewScreen',
    component: ClientReviewScreenComponent,
    canActivate: [AuthGuard],
    data: { title: 'reviewScreen' }
  },
  {
    path: 'view',
    component: ClientViewComponent,
    data: { title: 'view' }
  },
  {
    path: 'terms-and-condition',
    component: TermsAndConditionComponent,
    data: {title: 'termsAndConditionTitle'}
  },
  {
    path: 'vasco-step-one',
    component: ClientVascoStepOneComponent,
    data: {title: 'vascoStepOneTitle'}
  },
  {
    path: 'vasco-step-two',
    component: ClientVascoStepTwoComponent,
    data: {title: 'vascoStepTwoTitle'}
  },
  {
    path: 'vasco-step-three',
    component: ClientVascoStepThreeComponent,
    data: {title: 'vascoStepThreeTitle'}
  },
  {
    path: 'accountDetails',
    component: ClientAccountDetailsComponent,
    canActivate: [AuthGuard],
    data: { title: 'accountDetails' }
  },
  {
    path: 'view-advices',
    component: ClientViewAdvicesComponent,
    canActivate: [AuthGuard],
    data: { title: 'viewAdvices' }
  },
];

@NgModule({
  imports: [RouterModule.forRoot(routes, {})],
  exports: [RouterModule]
})
export class AppRoutingModule { }
