import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { TranslateLoader } from '@ngx-translate/core';
import { catchError, map } from 'rxjs/operators';
import { forkJoin, Observable, of } from 'rxjs';
import { FccGlobalConstant } from 'fccui';

@Injectable({
  providedIn: 'root'
})
// Only enable below service for local Angular Server and Development.
// Please uncomment this service from providers of app.module.ts to run local Angular Server.
export class ClientFccTranslationService implements TranslateLoader {

  constructor(private readonly http: HttpClient) { }

  // Added for local Angular Server and Development only.
  getTranslation(lang: string): Observable<any> {
    let loadLocalization = true;
    const displayLocalizationKeys = localStorage.getItem('displayLocalizationKeys');
    if (displayLocalizationKeys === undefined || displayLocalizationKeys === null
      || displayLocalizationKeys === '' || displayLocalizationKeys === "false") {
      loadLocalization = true;
    }
    else if (displayLocalizationKeys === "true") {
      loadLocalization = false;
    }
    if (loadLocalization) {
      return forkJoin([
        this.http.get(`restportal/getlocalizationdetails?language=${lang}`).pipe(),
        this.http.get(`./../../assets/i18n/${lang}/cash_${lang}.json`).pipe(),
        this.http.get(`./../../assets/i18n/${lang}/core_${lang}.json`).pipe(),
        this.http.get(`./../../assets/i18n/${lang}/loan_${lang}.json`).pipe(),
        this.http.get(`./../../assets/i18n/${lang}/trade_${lang}.json`).pipe(),
        this.http.get(`./../../assets/i18n/client_${lang}.json`).pipe()
      ]).pipe(map(([res1, res2, res3, res4, res5, res6]) => Object.assign(res2, res3, res4, res5, res6, res1)));
    }
    return of({});

  }
}
