'use strict';
const fs=require('node:fs'),path=require('node:path'),assert=require('node:assert/strict');
const root=path.join(__dirname,'../src/nso/farm');
const java=fs.readdirSync(root).filter(f=>f.endsWith('.java')).map(f=>fs.readFileSync(path.join(root,f),'utf8')).join('\n');
const labels=require('./UIPlanE')('Object.keys(errorMessages)');
const internal=new Set((
 'DAEMON_ALREADY_RUNNING DAEMON_CLOSED EXPECTED_OBJECT INVALID_CONTENT_LENGTH INVALID_CONTENT_TYPE INVALID_HASH INVALID_HOST INVALID_LEGACY_MEMBERS_MANIFEST '+
 'INVALID_LIVE_POLICY INVALID_P5_SLOTS INVALID_P5_WINDOW INVALID_POLICY_FIELDS INVALID_POLICY_KIND INVALID_PUBLIC_ORIGIN INVALID_RELAY_SOCKET INVALID_SALT INVALID_SECRET_REF '+
 'INVALID_SOCKET_OPTION INVALID_SOCKS_PARAMETERS JSON_CONTENT_TYPE_REQUIRED LEGACY_MEMBERS_MANIFEST_MISSING LITERAL_IPV4_REQUIRED LIVE_DIRECT_REQUIRES_SHARED_NETWORK '+
 'LIVE_MODE_TAKES_NO_POLICY LIVE_POLICY_SLOT_MISMATCH MAPPING_MISMATCH NOT_A_PROXY_POLICY OPTION_FIXED_BY_EGRESS_RELAY POLICY_REQUIRES_P5_MODE PROXY_POLICY_HAS_DIRECT_IP '+
 'PUBLIC_ORIGIN_REQUIRES_HTTPS TOKEN_FILE_PERMISSIONS TOO_MANY_PUBLIC_ORIGINS UNKNOWN_COMMAND UNSUPPORTED_PLATFORM'
).split(' '));
const thrown=new Set([...java.matchAll(/throw new (?:IllegalArgument|IllegalState)Exception\("([A-Z][A-Z0-9_]+)"\)/g)].map(m=>m[1]));
for(const key of java.match(/private static final Set<String> TERMINAL=Set.of\((.*?)\);/)[1].match(/[A-Z][A-Z0-9_]+/g))thrown.add(key);
assert.deepEqual([...thrown].filter(code=>!internal.has(code)&&!labels.includes(code)),[]);
assert.deepEqual(Array.from(labels).filter(k=>k!=='INVALID_ACCESS_TOKEN'&&!k.startsWith('STOP_BEFORE_CHANGING_')&&!java.includes(k)),[]);
console.log('PASS Vietnamese messages cover literal validation, state and terminal codes');
