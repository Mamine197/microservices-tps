import React from 'react';
import { useQuery } from '@apollo/client';
import { GET_ALL_TRANSACTIONS } from '../graphql/queries';

export default function TransactionList() {
  const { loading, error, data } = useQuery(GET_ALL_TRANSACTIONS);

  if (loading) return <p className="text-gray-500">Chargement des transactions...</p>;
  if (error) return <p className="text-red-500">Erreur : {error.message}</p>;

  return (
    <div className="bg-white p-4 rounded shadow">
      <h2 className="text-xl font-bold mb-4">Historique des Transactions</h2>
      <div className="space-y-2">
        {data.allTransactions.map((tx) => (
          <div key={tx.id} className="border p-3 rounded flex justify-between">
            <div>
              <p className="font-semibold">{tx.type} — Compte #{tx.compte?.id}</p>
              <p className="text-sm text-gray-500">{tx.date}</p>
            </div>
            <p className="font-bold">{tx.montant} DH</p>
          </div>
        ))}
      </div>
    </div>
  );
}
