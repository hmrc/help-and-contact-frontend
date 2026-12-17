/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package config.featuretoggle

import base.SpecBase
import config.featuretoggle.FeatureSwitch.ComplaintsToHMRCSectionHeading
import org.scalatest.BeforeAndAfterAll

class FeatureToggleSupportSpec extends SpecBase with FeatureToggleSupport with BeforeAndAfterAll {

  override def afterAll(): Unit =
    resetValue(ComplaintsToHMRCSectionHeading)

  "FeatureToggleSupport" when {

    "interacting with feature switches" must {

      "be able to enable a feature switch" in {

        enable(ComplaintsToHMRCSectionHeading)
        sys.props.get(ComplaintsToHMRCSectionHeading.name) mustBe Some(true.toString)
      }

      "be able to disable a feature switch" in {

        disable(ComplaintsToHMRCSectionHeading)
        sys.props.get(ComplaintsToHMRCSectionHeading.name) mustBe Some(false.toString)
      }

      "get value from sys.props when a value is set" in {

        setValue(ComplaintsToHMRCSectionHeading, false.toString)
        getValue(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe false.toString
      }

      "be able to reset a value" in {

        val valueFromApplicationConf: Boolean =
          frontendAppConfig.servicesConfig.getString(ComplaintsToHMRCSectionHeading.name).toBoolean

        setValue(ComplaintsToHMRCSectionHeading, (!valueFromApplicationConf).toString)
        valueFromApplicationConf == isEnabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe false

        resetValue(ComplaintsToHMRCSectionHeading)
        valueFromApplicationConf == isEnabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe true
      }

      "isEnabled" must {

        "be able to check the status of an enabled feature switch" in {

          enable(ComplaintsToHMRCSectionHeading)
          isEnabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe true
        }

        "be able to check the status of a disabled feature switch" in {

          disable(ComplaintsToHMRCSectionHeading)
          isEnabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe false
        }

        "load config from services config if nothing set in sysProps" in {

          sys.props -= ComplaintsToHMRCSectionHeading.name
          isEnabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe true
        }

        // Test getValue using FeatureSwitch
        "be able to get the value of a feature switch" in {
          enable(ComplaintsToHMRCSectionHeading)

          getValue(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe "true"
        }

        // Test getValue(String), setValue(String, String) and resetValue(String)
        "be able to set, get and reset a feature switch using its key" in {
          val key = ComplaintsToHMRCSectionHeading.name

          setValue(key, "false")
          getValue(key)(frontendAppConfig) mustBe "false"

          resetValue(key)
          sys.props.get(key) mustBe None
        }

        // Test resetAll
        "be able to reset all feature switches" in {
          enable(ComplaintsToHMRCSectionHeading)

          resetAll()

          FeatureSwitch.featureSwitches.foreach { featureSwitch =>
            sys.props.get(featureSwitch.name) mustBe None
          }
        }

        //Test Disabled
        "isDisabled" must {

          "return true when a feature switch is disabled" in {
            disable(ComplaintsToHMRCSectionHeading)

            isDisabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe true
          }

          "return false when a feature switch is enabled" in {
            enable(ComplaintsToHMRCSectionHeading)

            isDisabled(ComplaintsToHMRCSectionHeading)(frontendAppConfig) mustBe false
          }
        }
      }
    }
  }
}
