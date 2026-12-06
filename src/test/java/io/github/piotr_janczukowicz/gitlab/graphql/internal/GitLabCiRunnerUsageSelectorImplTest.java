package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiRunnerUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ciBuildCount\":\"1\"" + "," + "\"ciDuration\":\"1\"" + ","
            + "\"ciMinutesUsed\":\"1\"" + "," + "\"runner\":{\"accessLevel\": \"NOT_PROTECTED\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ciBuildCount());
        values.add(selector.ciDuration());
        values.add(selector.ciMinutesUsed());
        values.add(selector.runner(GitLabCiRunnerSelector::accessLevel));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiRunnerUsageSelectorImpl::new, GitLabCiRunnerUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        BigInteger.ONE, BigInteger.ONE, BigInteger.ONE, GitLabCiRunnerAccessLevel.NOT_PROTECTED);
    }
}
