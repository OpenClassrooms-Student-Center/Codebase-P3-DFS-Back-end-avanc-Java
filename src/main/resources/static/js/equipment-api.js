// Simulated inventory, shaped like the JSON of GET /api/equipment.
const SIMULATED_EQUIPMENT = [
    { id: 1, name: 'Dell Latitude 7450', category: 'Ordinateur portable', available: true, borrowerFirstName: null, borrowerLastName: null, borrowedAt: null, lastReturnedAt: '2026-11-18' },
    { id: 2, name: 'LG UltraFine 27"', category: 'Écran', available: true, borrowerFirstName: null, borrowerLastName: null, borrowedAt: null, lastReturnedAt: null },
    { id: 3, name: 'Logitech MX Keys', category: 'Clavier', available: true, borrowerFirstName: null, borrowerLastName: null, borrowedAt: null, lastReturnedAt: '2026-12-02' },
    { id: 4, name: 'Jabra Evolve2 65', category: 'Casque', available: true, borrowerFirstName: null, borrowerLastName: null, borrowedAt: null, lastReturnedAt: null },
];

const today = () => new Date().toISOString().slice(0, 10);

function find(id) {
    const item = SIMULATED_EQUIPMENT.find(item => item.id === id);
    if (!item) throw new Error('notFound');
    return item;
}

// Data access of the interface: the rest of the script reads and changes the inventory only through this object.
//
// Exercise 2: replace the simulated data with HTTP calls to the REST API.
//   list()                           GET /api/equipment, resolves to the array of equipment
//   borrow(id, firstName, lastName)  PUT /api/equipment/{id}/borrow with the body { firstName, lastName }
//   return(id)                       PUT /api/equipment/{id}/return
// When the API refuses an operation, throw new Error('refused') for a 400 and new Error('notFound') for a 404.
export const equipmentApi = {
    async list() {
        return SIMULATED_EQUIPMENT;
    },

    async borrow(id, firstName, lastName) {
        const item = find(id);
        if (!item.available) throw new Error('refused');
        Object.assign(item, { available: false, borrowerFirstName: firstName, borrowerLastName: lastName, borrowedAt: today() });
    },

    async return(id) {
        const item = find(id);
        if (item.available) throw new Error('refused');
        Object.assign(item, { available: true, borrowerFirstName: null, borrowerLastName: null, borrowedAt: null, lastReturnedAt: today() });
    },
};
