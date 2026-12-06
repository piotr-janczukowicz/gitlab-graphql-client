package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDesignVersionEventTest extends AbstractOpenStringEnumTest<GitLabDesignVersionEvent> {

    GitLabDesignVersionEventTest() {
        super(
                GitLabDesignVersionEvent.class,
                GitLabDesignVersionEvent::of,
                GitLabDesignVersionEvent::value,
                "unknown-value",
                GitLabDesignVersionEvent.UNRECOGNIZED);
    }
}
