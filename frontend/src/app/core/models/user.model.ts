export interface User {

    id?: string;
    firstName: string;
    lastName: string;
    email: string;
    defaultAiModel: string;
}

export type UserPayload = Omit<User, 'id'>;