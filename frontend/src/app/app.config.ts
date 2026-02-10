import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';

import { provideNzIcons } from 'ng-zorro-antd/icon';
import { AntDesignOutline } from '@ant-design/icons-angular/icons';

import { routes } from './app.routes';

const icons = [AntDesignOutline];

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),     // ✅ THIS WAS MISSING
    provideNzIcons(icons)
  ]
};
