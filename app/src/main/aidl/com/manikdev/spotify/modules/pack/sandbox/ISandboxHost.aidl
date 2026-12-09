package com.mochyy.mochymusic.modules.pack.sandbox;

import com.mochyy.mochymusic.modules.pack.sandbox.Blob;

// everything a sandboxed provider can reach in Sur: its own storage, http through Sur's guarded client, and the log
interface ISandboxHost {
    Blob get(String key);

    void set(String key, in Blob value);

    Blob http(in Blob head, in Blob body);

    void log(String message);
}
