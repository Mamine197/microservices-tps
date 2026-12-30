import React, { useState } from 'react';
import { useMutation } from '@apollo/client';
import { SAVE_COMPTE } from '../graphql/mutations';
import { GET_ALL_COMPTES } from '../graphql/queries';
import { TypeCompte } from '../graphql/types';

export default function CreateCompte() {
  const [solde, setSolde] = useState('');
  const [type, setType] = useState(TypeCompte.COURANT);

  const [saveCompte, { loading }] = useMutation(SAVE_COMPTE, {
    refetchQueries: [{ query: GET_ALL_COMPTES }],
  });

  const handleSubmit = async (e) => {
    e.preventDefault();
    await saveCompte({
      variables: {
        compte: { solde: parseFloat(solde), type },
      },
    });
    setSolde('');
  };

  return (
    <form onSubmit={handleSubmit} className="bg-white p-4 rounded shadow space-y-3">
      <h2 className="text-xl font-bold">Créer un Compte</h2>
      <input
        type="number"
        step="0.01"
        required
        placeholder="Solde"
        value={solde}
        onChange={(e) => setSolde(e.target.value)}
        className="w-full border p-2 rounded"
      />
      <select
        value={type}
        onChange={(e) => setType(e.target.value)}
        className="w-full border p-2 rounded"
      >
        <option value={TypeCompte.COURANT}>COURANT</option>
        <option value={TypeCompte.EPARGNE}>EPARGNE</option>
      </select>
      <button
        type="submit"
        disabled={loading}
        className="w-full py-2 bg-green-600 text-white rounded font-semibold"
      >
        {loading ? 'Création...' : 'Créer le compte'}
      </button>
    </form>
  );
}
