FROM node:20-alpine

WORKDIR /app

COPY package.json .
RUN npm install

COPY next.config.js .
COPY next-env.d.ts .
COPY tsconfig.json .
COPY src ./src

EXPOSE 3000

CMD ["npm", "run", "dev", "--", "--hostname", "0.0.0.0"]
