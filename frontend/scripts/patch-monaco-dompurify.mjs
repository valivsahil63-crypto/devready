import { writeFile, readFile } from 'node:fs/promises';

const expectedVersion = '3.5.1';
const specifier = 'monaco-editor/base/browser/dompurify/dompurify';
const file = new URL(import.meta.resolve(specifier));

await writeFile(file, "export { default } from 'dompurify';\n");

const patchedContent = await readFile(file, 'utf8');

if (!patchedContent.includes("from 'dompurify'")) {
  throw new Error('Failed to patch Monaco DOMPurify import.');
}

const { default: purify } = await import(specifier);

if (purify.version !== expectedVersion) {
  throw new Error(
    `Expected DOMPurify ${expectedVersion}, but found ${purify.version}.`
  );
}

console.log(`Monaco DOMPurify successfully patched to version ${purify.version}.`);