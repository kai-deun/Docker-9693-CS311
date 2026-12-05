FROM node:22-alpine

WORKDIR /app
COPY services/update-reservation/package.json ./
RUN npm install --omit=dev
COPY proto/ ./proto/
COPY services/update-reservation/src/ ./src/

EXPOSE 50051
CMD ["node", "src/index.js"]
