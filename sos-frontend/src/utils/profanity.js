const PROFANITY_TERMS = [
  'merda',
  'porra',
  'caralho',
  'foda',
  'foda-se',
  'foda se',
  'bosta',
  'puta',
  'puto',
  'piranha',
  'arrombado',
  'arrombada',
  'cabrao',
  'cabrão',
  'escroto',
  'escrota',
  'otário',
  'otaria',
  'otario',
  'viado',
  'vadia',
  'idiota',
  'burro',
  'desgraça',
  'desgraçado',
  'desgracado',
  'cu',
  'rola',
  'pau',
  'fodasse',
  'filho da puta',
  'filhodaputa',
  'safado',
  'vagabundo',
  'vagabunda'
]

function escapeRegExp(value) {
  return value.replace(/[.*+?^${}()|[\\]\\]/g, '\\$&')
}

const PROFANITY_PATTERN = new RegExp(
  `\\b(?:${PROFANITY_TERMS.map(escapeRegExp).join('|')})\\b`,
  'iu'
)

export function containsProfanity(value) {
  if (typeof value !== 'string') {
    return false
  }
  return PROFANITY_PATTERN.test(value)
}

export function containsProfanityInPayload(payload) {
  if (payload == null) {
    return false
  }
  if (typeof payload === 'string') {
    return containsProfanity(payload)
  }
  if (Array.isArray(payload)) {
    return payload.some(containsProfanityInPayload)
  }
  if (typeof payload === 'object') {
    return Object.values(payload).some(containsProfanityInPayload)
  }
  return false
}

export function getProfanityErrorMessage() {
  return 'Há termos ofensivos no formulário. Remova palavrões e tente novamente.'
}
