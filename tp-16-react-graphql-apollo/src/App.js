import React from 'react';
import { ApolloProvider } from '@apollo/client';
import { client } from './apollo/client';
import CompteList from './components/CompteList';
import CreateCompte from './components/CreateCompte';
import TransactionForm from './components/TransactionForm';
import TransactionList from './components/TransactionList';

export default function App() {
  return (
    <ApolloProvider client={client}>
      <div className="min-h-screen bg-gray-100 p-6">
        <h1 className="text-3xl font-bold text-center mb-6">Gestion des Comptes (GraphQL + Apollo)</h1>
        <div className="grid grid-cols-1 lg:grid-cols-2 gap-6 max-w-6xl mx-auto">
          <div className="space-y-6">
            <CreateCompte />
            <CompteList />
          </div>
          <div className="space-y-6">
            <TransactionForm />
            <TransactionList />
          </div>
        </div>
      </div>
    </ApolloProvider>
  );
}
