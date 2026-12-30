import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import {
  provideHttpClientTesting,
  HttpTestingController
} from '@angular/common/http/testing';
import { ProjetService } from './projet.service';
import { Projet } from '../models/projet.model';

describe('ProjetService', () => {
  let service: ProjetService;
  let httpMock: HttpTestingController;

  const api = 'http://localhost:8080/projet';

  const projet: Projet = {
    id: 1,
    sujet: 'Pipeline CI/CD'
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting()
      ]
    });

    service = TestBed.inject(ProjetService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should get all projets', () => {
    service.getAll().subscribe(result => {
      expect(result).toEqual([projet]);
    });

    const req = httpMock.expectOne(`${api}/all`);
    expect(req.request.method).toBe('GET');
    req.flush([projet]);
  });

  it('should get projet by id', () => {
    service.getById(1).subscribe(result => {
      expect(result).toEqual(projet);
    });

    const req = httpMock.expectOne(`${api}/get/1`);
    expect(req.request.method).toBe('GET');
    req.flush(projet);
  });

  it('should add a projet', () => {
    service.add(projet).subscribe(result => {
      expect(result).toEqual(projet);
    });

    const req = httpMock.expectOne(`${api}/add`);
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual(projet);
    req.flush(projet);
  });

  it('should update a projet', () => {
    const updated = {
      ...projet,
      sujet: 'Docker et Kubernetes'
    };

    service.update(updated).subscribe(result => {
      expect(result).toEqual(updated);
    });

    const req = httpMock.expectOne(`${api}/update`);
    expect(req.request.method).toBe('PUT');
    expect(req.request.body).toEqual(updated);
    req.flush(updated);
  });

  it('should delete a projet', () => {
    service.delete(1).subscribe();

    const req = httpMock.expectOne(`${api}/delete/1`);
    expect(req.request.method).toBe('DELETE');
    req.flush(null);
  });
});
