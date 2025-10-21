import { DOCUMENT } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ElementRef, Inject, Injectable, Renderer2 } from '@angular/core';
import { CommonService, CssLoaderService } from 'fccui';

@Injectable({
  providedIn: 'root'
})
export class ClientCssLoaderService extends CssLoaderService{

  constructor(
    @Inject(DOCUMENT) public document: any,
    protected http: HttpClient,
    protected commonService: CommonService
  ) { 
    super(
      document,
      http,
      commonService
    )
  }

  setCss(renderer2: Renderer2, elmRef: ElementRef) {
    this.removeExistingClientStyle(renderer2, 'clientStyles');
    const style = renderer2.createElement('style');
    // const cssFilePath = this.commonService.getContextPath() + '/content/FCCUI/assets/';
    const cssFilePath = 'assets/';
    //'/../../content/FCCUI/assets/client.css'
    this.http.get(cssFilePath + 'client.css', { responseType: 'text' })
     .subscribe(cssContent => {
      const text = renderer2.createText(cssContent);
      renderer2.setProperty(style, 'id', 'clientStyles');
      renderer2.appendChild(style, text);
      renderer2.appendChild(this.document.head, style);
     });
  }
}
