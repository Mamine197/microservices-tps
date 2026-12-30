import React, { useState } from 'react';
import { useMutation } from '@apollo/client';
import { ADD_TRANSACTION } from '../graphql/mutations';
import { GET_ALL_TRANSACTIONS } from '../graphql/queries';
import { TypeTransaction } from '../graphql/types';

export default function TransactionForm() {
  const [compteId, setCompteId] = useState('');
  const [montant, setMontant] = useState('');
  const [type, setType] = useState(TypeTransaction.DEPOT);

  const [addTransaction, { loading }] = useMutation(ADD_TRANSACTION, {
    refetchQueries: [{ query: GET_ALL_TRANSACTIONS }],
  });

  const handleSubmit = async (e) => {
    e.preventDefault();
    await addTransaction({
      variables: {
        transactionRequest: {
          compteId,
          montant: parseFloat(montant),
          type,
        },
      },
    });
    setMontant('');
  };

  return (
    <form onSubmit={handleSubmit} className="bg-white p-4 rounded shadow space-y-3">
      <h2 className="text-xl font-bold">Nouvelle Transaction</h2>
      <input
        type="text"
        required
        placeholder="ID Compte"
        value={compteId}
        onChange={(e) => setCompteId(e.target.value)}
        className="w-full border p-2 rounded"
      />
      <input
        type="number"
        step="0.01"
        required
        placeholder="Montant"
        value={montant}
        onChange={(e) => setMontant(e.target.value)}
        className="w-full border p-2 rounded"
      />
      <select
        value={type}
        onChange={(e) => setType(e.target.value)}
        className="w-full border p-2 rounded"
      >
        <option value={TypeTransaction.DEPOT}>DEPOT</option>
        <option value={TypeTransaction.RETRAIT}>RETRAIT</option>
      </select>
      <button
        type="submit"
        disabled={loading}
        className="w-full py-2 bg-indigo-600 text-white rounded font-semibold"
      >
        {loading ? 'Envoi...' : 'Valider'}
      </button>
    </form>
  );
}
