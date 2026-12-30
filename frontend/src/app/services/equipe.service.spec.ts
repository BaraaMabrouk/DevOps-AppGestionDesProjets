import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import {
  provideHttpClientTesting,
  HttpTestingController
} from '@angular/common/http/testing';
import { EquipeService } from './equipe.service';
import { Equipe } from '../models/equipe.model';

describe('EquipeService', () => {
  let service: EquipeService;
  let httpMock: HttpTestingController;

  const api = 'http://localhost:8080/equipe';

  const equipe: Equipe = {
    id: 1,
    nom: 'Equipe DevOps',
    specialite: 'INFORMATIQUE'
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting()
      ]
    });

    service = TestBed.inject(EquipeService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should get all equipes', () => {
    service.getAll().subscribe(result => {
      expect(result).toEqual([equipe]);
    });

    const req = httpMock.expectOne(`${api}/all`);
    expect(req.request.method).toBe('GET');
    req.flush([equipe]);
  });

  it('should get equipe by id', () => {
    service.getById(1).subscribe(result => {
      expect(result).toEqual(equipe);
    });

    const req = httpMock.expectOne(`${api}/get/1`);
    expect(req.request.method).toBe('GET');
    req.flush(equipe);
  });

  it('should add an equipe', () => {
    service.add(equipe).subscribe(result => {
      expect(result).toEqual(equipe);
    });

    const req = httpMock.expectOne(`${api}/add`);
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual(equipe);
    req.flush(equipe);
  });

  it('should update an equipe', () => {
    const updated = { ...equipe, nom: 'Equipe Angular' };

    service.update(updated).subscribe(result => {
      expect(result).toEqual(updated);
    });

    const req = httpMock.expectOne(`${api}/update`);
    expect(req.request.method).toBe('PUT');
    expect(req.request.body).toEqual(updated);
    req.flush(updated);
  });

  it('should delete an equipe', () => {
    service.delete(1).subscribe();

    const req = httpMock.expectOne(`${api}/delete/1`);
    expect(req.request.method).toBe('DELETE');
    req.flush(null);
  });

  it('should assign equipe to entreprise', () => {
    const assigned: Equipe = {
      ...equipe,
      entreprise: { id: 2 }
    };

    service.assignToEntreprise(1, 2).subscribe(result => {
      expect(result).toEqual(assigned);
    });

    const req = httpMock.expectOne(
      `${api}/assign-entreprise/1/2`
    );

    expect(req.request.method).toBe('PUT');
    expect(req.request.body).toEqual({});
    req.flush(assigned);
  });
});
