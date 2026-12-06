package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecurityTrainingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"isEnabled\":true" + "," + "\"isPrimary\":true" + "," + "\"logoUrl\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSecurityTrainingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.isEnabled());
        values.add(selector.isPrimary());
        values.add(selector.logoUrl());
        values.add(selector.name());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecurityTrainingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecurityTrainingSelectorImpl::new,
                GitLabProjectSecurityTrainingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, true, "x", "x", "x");
    }
}
