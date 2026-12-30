import React from 'react';
import { useQuery } from '@apollo/client';
import { GET_ALL_COMPTES } from '../graphql/queries';

export default function CompteList() {
  const { loading, error, data, refetch } = useQuery(GET_ALL_COMPTES);

  if (loading) return <p className="text-gray-500">Chargement des comptes...</p>;
  if (error) return <p className="text-red-500">Erreur : {error.message}</p>;

  return (
    <div className="bg-white p-4 rounded shadow">
      <div className="flex justify-between items-center mb-4">
        <h2 className="text-xl font-bold">Liste des Comptes</h2>
        <button onClick={() => refetch()} className="px-3 py-1 bg-blue-500 text-white rounded">
          Rafraîchir
        </button>
      </div>
      <div className="space-y-2">
        {data.allComptes.map((compte) => (
          <div key={compte.id} className="border p-3 rounded flex justify-between">
            <div>
              <p className="font-semibold">Compte #{compte.id} ({compte.type})</p>
              <p className="text-sm text-gray-500">Créé le : {compte.dateCreation}</p>
            </div>
            <p className="font-bold text-green-600">{compte.solde} DH</p>
          </div>
        ))}
      </div>
    </div>
  );
}
