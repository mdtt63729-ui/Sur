package com.manikdev.spotify.modules.pack.sandbox;

import com.manikdev.spotify.modules.pack.sandbox.Blob;

// how a slow call in the sandbox answers Sur
oneway interface ISandboxReply {
    void step(in Blob json);

    void done(in Blob json);

    void failed(String message);
}
